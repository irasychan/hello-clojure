(ns learn-clojure.14-clojurescript-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.14-clojurescript :as ex]))

(deftest host-interop-test
  (testing "shout"
    (is (= "HELLO" (ex/shout "hello")))
    (is (= "CLOJURE" (ex/shout "clojure")))
    (is (= "" (ex/shout ""))))
  (testing "parse-int"
    (is (= 42 (ex/parse-int "42")))
    (is (= -7 (ex/parse-int "-7")))
    (is (= 0 (ex/parse-int "0"))))
  (testing "string-length"
    (is (= 5 (ex/string-length "hello")))
    (is (= 0 (ex/string-length "")))
    (is (= 13 (ex/string-length "ClojureScript"))))
  (testing "make-date"
    (is (true? (ex/make-date)))))

(deftest reader-conditionals-test
  (testing "platform"
    (is (= :jvm (ex/platform))))
  (testing "current-time-ms"
    (let [t (ex/current-time-ms)]
      (is (number? t))
      (is (> t 0))))
  (testing "sqrt"
    (is (= 4.0 (ex/sqrt 16)))
    (is (= 3.0 (ex/sqrt 9)))
    (is (= 0.0 (ex/sqrt 0)))))

(deftest platform-differences-test
  (testing "safe-divide"
    (is (= 0.5 (ex/safe-divide 1 2)))
    (is (double? (ex/safe-divide 1 3)))
    (is (= 2.5 (ex/safe-divide 10 4))))
  (testing "nan?"
    (is (true? (ex/nan? Double/NaN)))
    (is (false? (ex/nan? 42)))
    (is (false? (ex/nan? 0.0))))
  (testing "infinity?"
    (is (true? (ex/infinity? Double/POSITIVE_INFINITY)))
    (is (true? (ex/infinity? Double/NEGATIVE_INFINITY)))
    (is (false? (ex/infinity? 42)))
    (is (true? (ex/infinity? (/ 1.0 0))))))

(deftest data-conversion-test
  (testing "clj-map->java"
    (let [result (ex/clj-map->java {:a 1 :b 2})]
      (is (instance? java.util.HashMap result))
      (is (= 1 (.get result :a)))
      (is (= 2 (.get result :b)))))
  (testing "java-map->clj"
    (let [hm (doto (java.util.HashMap.)
               (.put "name" "Alice")
               (.put "age" 30))]
      (is (= {"name" "Alice" "age" 30} (ex/java-map->clj hm)))))
  (testing "clj-vec->java"
    (let [result (ex/clj-vec->java [1 2 3])]
      (is (instance? java.util.ArrayList result))
      (is (= 1 (.get result 0)))
      (is (= 3 (.size result))))))

(deftest portable-functions-test
  (testing "format-greeting"
    (is (= "Hello, Alice!" (ex/format-greeting "alice")))
    (is (= "Hello, Bob!" (ex/format-greeting "bob"))))
  (testing "deep-merge"
    (is (= {:a {:b 1 :c 3 :d 4}}
           (ex/deep-merge {:a {:b 1 :c 2}} {:a {:c 3 :d 4}})))
    (is (= {:x 2 :y 3}
           (ex/deep-merge {:x 1} {:x 2 :y 3})))
    (is (= {:a {:b {:c 1 :d 2}}}
           (ex/deep-merge {:a {:b {:c 1}}} {:a {:b {:d 2}}}))))
  (testing "toggle-set"
    (is (= #{:b} (ex/toggle-set #{:a :b} :a)))
    (is (= #{:a :b :c} (ex/toggle-set #{:a :b} :c)))
    (is (= #{} (ex/toggle-set #{:a} :a)))))
