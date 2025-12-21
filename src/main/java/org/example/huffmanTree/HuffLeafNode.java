package org.example.huffmanTree;

import java.util.Comparator;

public class HuffLeafNode implements HuffBaseNode  {
    private char element;
    private int weight;
    public static final Comparator<HuffLeafNode> compareweight=(a, b)->{
        if(a.weight<b.weight){
            return -1;
        }else if(a.weight==b.weight){
            return 0;
        }else{
            return 1;
        }
    };
    public HuffLeafNode(char element, int weight) {
        this.element = element;
        this.weight = weight;
    }
    @Override
    public boolean isLeaf() {
        return true;
    }

    @Override
    public int weight() {
        return weight;
    }

    public char getElement(){
        return element;
    }
    @Override
    public String toString() {
        return "HuffLeafNode{" +
                "element=" + element +
                ", weight=" + weight +
                '}';
    }
}
