(ns learn-clojure.02-collections-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.02-collections :as ex]))

(deftest vectors-test
  (testing "first of [10 20 30]"
    (is (= 10 (ex/first-element))))
  (testing "last of [10 20 30]"
    (is (= 30 (ex/last-element))))
  (testing "count of 5-element vector"
    (is (= 5 (ex/vector-count))))
  (testing "conj adds to end of vector"
    (is (= [1 2 3 4] (ex/conj-to-vector))))
  (testing "nth at index 2"
    (is (= :c (ex/nth-element)))))

(deftest lists-test
  (testing "conj adds to front of list"
    (is (= '(1 2 3 4) (ex/conj-to-list))))
  (testing "vectors and lists with same elements are equal"
    (is (= true (ex/list-vs-vector)))))

(deftest maps-test
  (testing "keyword as function to get value"
    (is (= "Alice" (ex/get-from-map))))
  (testing "assoc adds key-value pair"
    (is (= {:a 1 :b 2} (ex/assoc-map))))
  (testing "dissoc removes key"
    (is (= {:a 1 :c 3} (ex/dissoc-map))))
  (testing "keys returns the keys"
    (is (= #{:x :y} (ex/map-keys)))))

(deftest sets-test
  (testing "contains? checks membership"
    (is (= true (ex/contains-element?))))
  (testing "into merges sets"
    (is (= #{1 2 3 4} (ex/set-union))))
  (testing "disj removes element"
    (is (= #{1 3} (ex/disj-from-set)))))

(deftest nested-test
  (testing "get-in for nested map"
    (is (= "Bob" (ex/nested-get))))
  (testing "get-in with vector index"
    (is (= 85 (ex/nested-vector-access)))))
