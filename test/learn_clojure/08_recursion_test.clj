(ns learn-clojure.08-recursion-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.08-recursion :as ex]))

(deftest factorial-test
  (testing "factorial of 0"
    (is (= 1 (ex/factorial 0))))
  (testing "factorial of 5"
    (is (= 120 (ex/factorial 5))))
  (testing "factorial of 10"
    (is (= 3628800 (ex/factorial 10)))))

(deftest fibonacci-test
  (testing "fib(0) = 0"
    (is (= 0 (ex/fibonacci 0))))
  (testing "fib(1) = 1"
    (is (= 1 (ex/fibonacci 1))))
  (testing "fib(5) = 5"
    (is (= 5 (ex/fibonacci 5))))
  (testing "fib(10) = 55"
    (is (= 55 (ex/fibonacci 10)))))

(deftest collection-recursion-test
  (testing "my-count"
    (is (= 3 (ex/my-count [1 2 3])))
    (is (= 0 (ex/my-count []))))
  (testing "my-reverse"
    (is (= [3 2 1] (ex/my-reverse [1 2 3])))
    (is (= [] (ex/my-reverse [])))))

(deftest multi-accumulator-test
  (testing "sum-until"
    (is (= 15 (ex/sum-until 5)))
    (is (= 55 (ex/sum-until 10))))
  (testing "power"
    (is (= 1024 (ex/power 2 10)))
    (is (= 1 (ex/power 5 0)))
    (is (= 27 (ex/power 3 3)))))
