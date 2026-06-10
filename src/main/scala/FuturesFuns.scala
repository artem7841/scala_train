import org.jsoup.Jsoup

import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration.DurationInt
import scala.concurrent.{Await, Future}
import scala.io.StdIn
import scala.jdk.CollectionConverters.CollectionHasAsScala
import scala.math.BigInt.int2bigInt

object FuturesFuns {

  def a(i: Int): Future[String] = Future {
    i.toString
  }

  def b(s: String): Future[Short] = Future {
    2
  }

  val c = doInOrder(a, b)(2)

  def f1(): Unit = {
    val resultFuture = for {
      n1 <- Future { Thread.sleep(1000); 2 }
      n2 <- Future { Thread.sleep(1000); 40 }
    } yield n1 + n2

    val finalValue = Await.result(resultFuture, 3.seconds)

    println(s"Результат: $finalValue")
  }

  def f2(): Unit = {
    val res = Future {Thread.sleep(1000); 40}.flatMap(n1 =>
      Future { Thread.sleep(1000); 2}.map(n2 => {
        println(n1+n2)
      })
    )
    Await.result(res, 4.seconds)
  }

  def doInOrder[T, U, V](f: T => Future[U], g: U => Future[V]): T => Future[V] = { // g(f(t))
    (t: T) => {
      for {
        n1 <- f(t)
        n2 <- g(n1)
      } yield n2
    }
  }

  def doInOrder15[T, U, V](f: T => Future[U], g: U => Future[V]): T => Future[V] = { // g(f(t))
    (t: T) => {
      f(t).flatMap(n => g(n))
    }
  }

  def doInOrder2[T](funs: (T => Future[T])*): T => Future[T] = { // g(f(t))
    (t: T) => {
      funs.foldLeft(Future.successful(t)) { (cur, next) =>
        cur.flatMap(value => next(value))
      }
    }
  }

  def doTogether[T, U, V](f: T => Future[U], g: T => Future[V]): T => Future[(U, V)] = { // g(f(t))
    (t: T) => {
      val a1 = f(t)
      val a2 = g(t)
      for {
        n1 <- a1
        n2 <- a2
      } yield (n1, n2)
    }
  }

  def futseq[T](ffs: Seq[Future[T]]): Future[Seq[T]] = {
    Future.sequence(ffs)
  }

  def repeat[T](action: => T, until: T => Boolean): Future[T] = {
    Future { action }.flatMap {result =>
      Future { until(result) }.flatMap(n =>
        if (n) Future.successful(result) else repeat(action, until))
    }
  }

  def countSimple(n: Int): Int = {
    val p = Runtime.getRuntime.availableProcessors()
    val chunks = (1 to n).grouped(n / p).toList

    val seq = chunks.map {chunk =>
      Future { chunk.count(a => a.isProbablePrime(100)) }
    }
    Await.result(Future.sequence(seq).map(n => n.sum), 5.seconds)
  }

  def countServer(): Unit = {

    val res: Future[Unit] = for {
      url <- Future {
        StdIn.readLine()
      }
      document <- Future {
        Jsoup.connect(url).userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64)").timeout(5000).get()
      }
      links <- Future {
        document.select("a[href]").asScala.map(el =>
          el.absUrl("href")).filter(_.nonEmpty).toSeq
      }
    } yield links.distinct.foreach(println)

    Await.result(res, 30.seconds)
  }

  def countServer2(): Map[String, Int] = {

    val res: Future[Seq[String]] = for {
      url <- Future {
        StdIn.readLine()
      }
      document <- Future {
        Jsoup.connect(url).userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64)").timeout(5000).get()
      }
      links <- Future {
        document.select("a[href]").asScala.map(el =>
          el.absUrl("href")).filter(_.nonEmpty).toSeq
      }
    } yield links

    val finalseq: Future[Seq[String]] = res.flatMap(s => {
      Future.sequence(s.map(l => Future {
        val response = Jsoup.connect(l).userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64)").timeout(5000).execute()
        val head = response.header("Server")
        head
      }))
    })

    val finalMap: Future[Map[String, Int]] = finalseq.map(n => {
      val gr = n.groupBy(identity)
      gr.map { case (word, list) => (word, list.size) }
    })

    Await.result(finalMap, 60.seconds)
  }
}
