(ns learn-clojure.09-threading-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.09-threading :as ex]))

(deftest thread-first-test
  (testing "transform-map"
    (is (= {:name "Alice" :active true} (ex/transform-map))))
  (testing "process-string"
    (is (= "HELLO WORLD" (ex/process-string)))))

(deftest thread-last-test
  (testing "pipeline: filter, map, reduce"
    (is (= 220 (ex/pipeline))))
  (testing "word-pipeline"
    (is (= "THE-QUICK-BROWN-FOX" (ex/word-pipeline)))))

(deftest some-threading-test
  (testing "safe-lookup - found"
    (is (= 42 (ex/safe-lookup {:a {:b 42}} :a :b))))
  (testing "safe-lookup - nil along the way"
    (is (nil? (ex/safe-lookup {:a {:b 42}} :x :b)))))

(deftest unthreaded-test
  (testing "-> 5 (+ 3) (* 2) = 16"
    (is (= 16 (ex/unthreaded-first))))
  (testing "->> 5 (+ 3) (* 2) = 16"
    (is (= 16 (ex/unthreaded-last)))))
