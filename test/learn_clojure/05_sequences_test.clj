(ns learn-clojure.05-sequences-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.05-sequences :as ex]))

(deftest map-test
  (testing "double-all"
    (is (= '(2 4 6) (ex/double-all [1 2 3])))
    (is (= '() (ex/double-all []))))
  (testing "extract-names"
    (is (= '("Alice" "Bob") (ex/extract-names [{:name "Alice"} {:name "Bob"}])))))

(deftest filter-test
  (testing "only-evens"
    (is (= '(2 4 6) (ex/only-evens [1 2 3 4 5 6])))
    (is (= '() (ex/only-evens [1 3 5]))))
  (testing "remove-nils"
    (is (= '(1 2 3) (ex/remove-nils [1 nil 2 nil 3])))
    (is (= '() (ex/remove-nils [nil nil])))))

(deftest reduce-test
  (testing "sum"
    (is (= 10 (ex/sum [1 2 3 4])))
    (is (= 0 (ex/sum []))))
  (testing "find-max"
    (is (= 9 (ex/find-max [3 1 4 1 5 9 2 6]))))
  (testing "word-lengths"
    (is (= {"hi" 2 "hello" 5} (ex/word-lengths ["hi" "hello"])))))

(deftest take-drop-partition-test
  (testing "first-three"
    (is (= '(0 1 2) (ex/first-three (range 10)))))
  (testing "skip-two"
    (is (= '(3 4 5) (ex/skip-two [1 2 3 4 5]))))
  (testing "pairs"
    (is (= '((1 2) (3 4)) (ex/pairs [1 2 3 4])))))

(deftest combining-operations-test
  (testing "sum-of-squares-of-evens"
    (is (= 20 (ex/sum-of-squares-of-evens [1 2 3 4 5])))
    (is (= 0 (ex/sum-of-squares-of-evens [1 3 5])))))
