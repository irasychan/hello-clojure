(ns learn-clojure.01-values-and-types-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.01-values-and-types :as ex]))

(deftest numbers-test
  (testing "6 * 7 = 42"
    (is (= 42 (ex/integer-answer))))
  (testing "1/3 is a ratio"
    (is (= 1/3 (ex/ratio-answer))))
  (testing "arithmetic: (+ 10 (* 3 4)) = 22"
    (is (= 22 (ex/arithmetic-answer)))))

(deftest strings-test
  (testing "str concatenation"
    (is (= "Hello, World!" (ex/greeting-string))))
  (testing "count of \"Clojure\" is 7"
    (is (= 7 (ex/string-length-answer)))))

(deftest booleans-and-nil-test
  (testing "0 is truthy in Clojure"
    (is (= true (ex/truthy-zero?))))
  (testing "empty string is truthy in Clojure"
    (is (= true (ex/truthy-empty-string?))))
  (testing "nil is falsy"
    (is (= false (ex/nil-is-falsy?)))))

(deftest keywords-test
  (testing ":hello evaluates to itself"
    (is (= :hello (ex/keyword-identity))))
  (testing "keyword from string"
    (is (= :world (ex/keyword-from-string)))))

(deftest type-checking-test
  (testing "42 is a number"
    (is (= true (ex/type-of-42))))
  (testing ":test is a keyword"
    (is (= true (ex/type-of-keyword))))
  (testing "nil? nil is true"
    (is (= true (ex/nil-check)))))
