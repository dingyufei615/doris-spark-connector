package org.apache.doris.spark.util

import scala.jdk.CollectionConverters._
import scala.collection.immutable.Seq

object ScalaConverter {
  def javaListToScalaSeq[T](javaList: java.util.List[T]): Seq[T] = {
    javaList.asScala.toSeq
  }

  // 你可以添加其他需要的转换方法
  def javaSetToScalaSet[T](javaSet: java.util.Set[T]): scala.collection.immutable.Set[T] = {
    javaSet.asScala.toSet
  }

  def javaMapToScalaMap[K, V](javaMap: java.util.Map[K, V]): scala.collection.immutable.Map[K, V] = {
    javaMap.asScala.toMap
  }
}

