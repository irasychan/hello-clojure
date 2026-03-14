(ns learn-clojure.03-functions-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.03-functions :as ex]))

(deftest defining-functions-test
  (testing "double-it"
    (is (= 10 (ex/double-it 5)))
    (is (= 0 (ex/double-it 0)))
    (is (= -6 (ex/double-it -3))))
  (testing "square"
    (is (= 25 (ex/square 5)))
    (is (= 0 (ex/square 0)))
    (is (= 9 (ex/square -3))))
  (testing "absolute-value"
    (is (= 5 (ex/absolute-value 5)))
    (is (= 5 (ex/absolute-value -5)))
    (is (= 0 (ex/absolute-value 0)))))

(deftest multi-arity-test
  (testing "greet-person with no args"
    (is (= "Hello, stranger!" (ex/greet-person))))
  (testing "greet-person with name"
    (is (= "Hello, Alice!" (ex/greet-person "Alice")))))

(deftest anonymous-functions-test
  (testing "make-adder"
    (is (= 8 ((ex/make-adder 5) 3)))
    (is (= 10 ((ex/make-adder 0) 10))))
  (testing "make-multiplier"
    (is (= 12 ((ex/make-multiplier 3) 4)))
    (is (= 0 ((ex/make-multiplier 0) 99)))))

(deftest higher-order-functions-test
  (testing "apply-twice"
    (is (= 7 (ex/apply-twice inc 5)))
    (is (= 20 (ex/apply-twice #(* 2 %) 5))))
  (testing "apply-to-five"
    (is (= 6 (ex/apply-to-five inc)))
    (is (= 25 (ex/apply-to-five #(* % %))))))

(deftest variadic-functions-test
  (testing "sum-all"
    (is (= 10 (ex/sum-all 1 2 3 4)))
    (is (= 0 (ex/sum-all)))
    (is (= 42 (ex/sum-all 42)))))
