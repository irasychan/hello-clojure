(ns learn-clojure.13-hiccup-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.13-hiccup :as ex]))

(deftest basic-elements-test
  (testing "greeting-div"
    (is (= [:div "Hello, World!"] (ex/greeting-div))))
  (testing "link-to"
    (is (= [:a {:href "/home"} "Home"] (ex/link-to "/home" "Home")))
    (is (= [:a {:href "https://example.com"} "Example"]
           (ex/link-to "https://example.com" "Example"))))
  (testing "image"
    (is (= [:img {:src "cat.png" :alt "A cat"}] (ex/image "cat.png" "A cat")))))

(deftest nesting-test
  (testing "nav-bar"
    (is (= [:nav [:a {:href "/home"} "Home"] [:a {:href "/about"} "About"]]
           (ex/nav-bar [["/home" "Home"] ["/about" "About"]])))
    (is (= [:nav] (ex/nav-bar []))))
  (testing "unordered-list"
    (is (= [:ul [:li "a"] [:li "b"] [:li "c"]]
           (ex/unordered-list ["a" "b" "c"])))
    (is (= [:ul] (ex/unordered-list [])))))

(deftest conditional-rendering-test
  (testing "maybe-error"
    (is (= [:div.error "Oops"] (ex/maybe-error "Oops")))
    (is (nil? (ex/maybe-error nil))))
  (testing "login-status"
    (is (= [:span "Welcome, Alice"] (ex/login-status "Alice")))
    (is (= [:a {:href "/login"} "Log in"] (ex/login-status nil)))))

(deftest dynamic-content-test
  (testing "todo-list"
    (is (= [:ul [:li {:class "done"} "A"] [:li {:class "pending"} "B"]]
           (ex/todo-list [{:text "A" :done true} {:text "B" :done false}]))))
  (testing "table-row"
    (is (= [:tr [:td "a"] [:td "b"] [:td "c"]]
           (ex/table-row ["a" "b" "c"]))))
  (testing "data-table"
    (is (= [:table
            [:thead [:tr [:th "Name"] [:th "Age"]]]
            [:tbody [:tr [:td "Alice"] [:td 30]]
                    [:tr [:td "Bob"] [:td 25]]]]
           (ex/data-table ["Name" "Age"] [["Alice" 30] ["Bob" 25]])))))

(deftest composing-components-test
  (testing "card"
    (is (= [:div.card [:h2.card-title "Title"] [:p.card-body "Body"]]
           (ex/card "Title" "Body"))))
  (testing "card-list"
    (is (= [:div.card-list
            [:div.card [:h2.card-title "T1"] [:p.card-body "B1"]]
            [:div.card [:h2.card-title "T2"] [:p.card-body "B2"]]]
           (ex/card-list [{:title "T1" :body "B1"}
                          {:title "T2" :body "B2"}])))))
