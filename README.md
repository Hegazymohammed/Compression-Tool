# Compression Tool

A text compression tool in Java, based on **Huffman coding**.
Characters that appear often get short codes, and rare characters get long codes, so the file needs fewer bits.

I am building it step by step to practise data structures, file handling and unit testing.

## How it works

1. Read the file and count how often each character appears.
2. Put every character in a priority queue, ordered by its count.
3. Join the two smallest trees again and again until one Huffman tree is left.
4. Walk the tree to get the code of each character: left is `0`, right is `1`.
5. Write the code table and the encoded text as bits.

## Status

| Step | Status |
|---|---|
| Count characters | Done |
| Build the Huffman tree | Done |
| Create the code table | In progress: the length of codes that end in `0` needs a fix |
| Write the compressed file | In progress |
| Decompress | Not started |

## Example

```java
Map<Character, Integer> counts = Map.of('C', 32, 'D', 42, 'E', 120, 'K', 7,
                                        'L', 42, 'M', 24, 'U', 37, 'Z', 2);

HuffTree tree = HuffTree.buildTree(counts);

tree.encode('E');   // "0": the most common character gets the shortest code
tree.encode('Z');   // a long code, because Z is rare
```

## Project structure

```
src/main/java/org/example
├── huffmanTree   tree nodes, tree building and character codes
└── io            file reading and character counting
```

## Build

Requirements: Java 25 and Maven.

```bash
mvn compile
```

The tests do not run yet: the bit writer class they use is still missing from the repository.

## Next steps

- Add the bit writer and restore the sample text file, so that all tests run
- Store the real length of each code
- Add decompression and a command line entry point
