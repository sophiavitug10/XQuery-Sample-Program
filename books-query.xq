xquery version "3.1";

(: ========================================================== :)
(: NAMESPACE DECLARATION FOR USER-DEFINED FUNCTIONS :)
(: ========================================================== :)
(: This declaration binds the "local" prefix to a namespace URI.
   Without this declaration, calling local:minPrice(...) would fail 
   because the "local" prefix would be undefined. :)
declare namespace local = "http://example.com/my-functions";

(: ========================================================== :)
(: USER-DEFINED FUNCTION EXAMPLE :)
(: ========================================================== :)
(: This function finds books cheaper than a specified price.
   The function name must be prefixed (local:minPrice) and the 
   prefix must be declared in the namespace section above. :)
declare function local:minPrice($books, $maxPrice) {
  $books[price < $maxPrice]
};

let $books := doc("books.xml")/library/book

return
<results>

    <!-- ===================== -->
    <!-- STRING FUNCTIONS -->
    <!-- ===================== -->
    <string-functions>
        {
            for $b in $books
            return
                <book>
                    <original-title>{ $b/title/text() }</original-title>
                    <upper-case>{ upper-case($b/title) }</upper-case>
                    <lower-case>{ lower-case($b/title) }</lower-case>
                    <title-length>{ string-length($b/title) }</title-length>
                    <contains-XML>{ contains($b/title, "XML") }</contains-XML>
                    <substring-example>{ substring($b/title, 1, 7) }</substring-example>
                </book>
        }
    </string-functions>

    <!-- ===================== -->
    <!-- NAMESPACE AND CUSTOM FUNCTIONS -->
    <!-- ===================== -->
    <namespace-and-custom-functions>
        <!-- 
            CORRECT FUNCTION CALL: Using local:minPrice(...) works because:
            1. The "local" namespace is declared at the top: declare namespace local = "...";
            2. The function is defined with the local: prefix
            3. The function call uses the correct prefix and parameters
        -->
        <books-under-20>
            {
                for $b in local:minPrice($books, 20)
                return <book>
                    <title>{ $b/title/text() }</title>
                    <price>{ $b/price/text() }</price>
                </book>
            }
        </books-under-20>
        
        <!-- 
            IMPORTANT: This example demonstrates why namespace declarations matter.
            If the "declare namespace local = ..." line were missing from the prolog,
            calling local:minPrice(...) would result in:
            - QName xs:QName: prefix local is not defined
            - Or simply: "no results"
            
            This is a common source of errors when working with user-defined functions.
        -->
        <books-affordable>
            {
                for $b in local:minPrice($books, 15)
                order by $b/price descending
                return <affordable-book>
                    <title>{ $b/title/text() }</title>
                    <price>{ $b/price/text() }</price>
                </affordable-book>
            }
        </books-affordable>
    </namespace-and-custom-functions>

    <!-- ===================== -->
    <!-- NUMERIC FUNCTIONS -->
    <!-- ===================== -->
    <numeric-functions>
        <total-books>{ count($books) }</total-books>
        <average-price>{ avg($books/price) }</average-price>
        <max-price>{ max($books/price) }</max-price>
        <min-price>{ min($books/price) }</min-price>
        <rounded-first-price>
            { round($books[1]/price) }
        </rounded-first-price>
    </numeric-functions>

    <!-- ===================== -->
    <!-- SEQUENCE FUNCTIONS -->
    <!-- ===================== -->
    <sequence-functions>
        <first-book-title>{ head($books)/title }</first-book-title>
        <last-book-title>{ tail($books)[last()]/title }</last-book-title>
        <first-two-books>
            {
                subsequence($books, 1, 2)/title
            }
        </first-two-books>
        <reversed-titles>
            {
                for $t in reverse($books/title)
                return <title>{ $t }</title>
            }
        </reversed-titles>
    </sequence-functions>

</results>
