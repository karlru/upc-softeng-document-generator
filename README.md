# Document generator

Create documents and export them to HTML or Markdown.
Implemented using the visitor pattern.
Also includes a statistics visitor to count the number of elements.

## Class diagram

![Class diagram](class-diagram.png)

## Explanation

The `DocumentStatisticsVisitor`, `DocumentHtmlExporter` and `DocumentMarkdownExporter` are visitors that can visit instances of `DocumentElement` to do their specific tasks.

Each of them work using their own state, without modifying any of the document elements themselves. This makes it possible for multiple visitors to work on the same document elements without interrupting or changing eachother's output.

The document elements only carry their data and do not handle anything when it comes to parsing, as that is handled fully by the visitors.

To add a new visitor, only one new class needs to be created for that specific visitor, implementing the `DocumentVisitor` interface. Nothing else has to be changed.

If a new element type is introduced (eg a hyperlink), the `DocumentVisitor` interface has to be modified (with a new `visit` method) to accommodate the new type. Consequently, all concrete implementations of the interface have to be modified as well.
