package org.example.huffmanTree;

import java.nio.charset.StandardCharsets;
import java.util.*;

public class HuffTree implements Comparable<HuffTree> {
    private   final HuffBaseNode root;

    /**
     * Constructors
     */
    public HuffTree(char el, int wt) {
        root = new HuffLeafNode(el, wt);
    }

    public HuffTree(HuffBaseNode l, HuffBaseNode r, int wt) {
        root = new HuffInternalNode(l, r, wt);
    }


    public HuffBaseNode root() {
        return root;
    }

    int weight() // Weight of tree is weight of root
    {
        return root.weight();
    }

    @Override
    public int compareTo(HuffTree that) {
        int cmp = Integer.compare(this.weight(), that.weight());
        if (cmp != 0) return cmp;


        return Boolean.compare(
                root instanceof HuffInternalNode,
                that.root instanceof HuffInternalNode
        );
    }
    public static HuffTree buildTree(Map<Character,Integer>frequences){
         Queue<HuffTree>nodes=new PriorityQueue<>();
         frequences.forEach((key,value)->{
             nodes.add(new HuffTree(key,value));
         });
         return buildTree(nodes);
    }
    public static HuffTree buildTree(Queue<HuffTree>nodes){
        if(nodes.isEmpty()){
            return null;
        }
        HuffTree left,right,newNode;
        while (nodes.size()>1){
              left=nodes.poll();
              right=nodes.poll();
              newNode=new HuffTree(left.root(), right.root(),left.weight()+ right.weight());
            nodes.add(newNode);
        }
        return nodes.poll();
    }

    public static void printInOrder(HuffBaseNode node){
        if(node==null){
            return;
        }
        if(node.isLeaf()){
            System.out.println(node);
        }else{
            System.out.println(node.weight());
             printInOrder( ((HuffInternalNode) node).left());
             printInOrder(((HuffInternalNode) node).right());
        }
    }

    public   String encode(char target){

        StringBuilder builder = new StringBuilder();
        if (!encode(root, builder, target)) {
            throw new IllegalArgumentException("Character not found: " + target);
        }
        return builder.toString();
    }
    public   Map<Character,String> geAllEncode( ){
        Map<Character,String>prefixCharacter=new HashMap<>();
        StringBuilder builder = new StringBuilder();
         getAllEncode(root, builder, prefixCharacter) ;


        return prefixCharacter;
    }

    public Map<Character, HuffCode>getTableOfPrefix(){
        Map<Character,HuffCode>tables =new HashMap<>();
         this.geAllEncode().forEach((key,value)->{
              tables.put(key,toBitSet(value));
        });
      return tables;
    }

    private static HuffCode toBitSet(String code) {
        BitSet bits = new BitSet(code.length());
        for (int i = 0; i < code.length(); i++) {
            if (code.charAt(i) == '1') {
                bits.set(i);
            }
        }
        return new HuffCode(bits,bits.length());
    }
    public static boolean encode(HuffBaseNode node, StringBuilder builder, char target) {
        if (node == null) {
            return false;
        }

        if (node instanceof HuffLeafNode leaf) {
            return leaf.getElement() == target;
        }

        if (node instanceof HuffInternalNode internal) {


            builder.append('0');
            if (encode(internal.left(), builder, target)) {
                return true;
            }
            builder.deleteCharAt(builder.length() - 1);


            builder.append('1');
            if (encode(internal.right(), builder, target)) {
                return true;
            }
            builder.deleteCharAt(builder.length() - 1);
        }

        return false;
    }




    public static void getAllEncode(HuffBaseNode node, StringBuilder builder, Map<Character,String>target) {
        if (node == null) {
            return  ;
        }

        if (node instanceof HuffLeafNode leaf) {
            target.put(leaf.getElement(), builder.toString());
            return   ;
        }


        if (node instanceof HuffInternalNode internal) {


            builder.append('0');
            getAllEncode(internal.left(), builder, target);

            builder.deleteCharAt(builder.length() - 1);


            builder.append('1');
            getAllEncode(internal.right(), builder, target) ;

            builder.deleteCharAt(builder.length() - 1);
        }


    }




}
