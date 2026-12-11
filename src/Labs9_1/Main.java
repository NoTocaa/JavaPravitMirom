package Labs9_1;

import java.util.Scanner;

public class Main {
    static class Node {
        int key;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Node root = null;

        while (input.hasNext()) {
            String command = input.next();
            int x = input.nextInt();

            switch (command) {
                case "insert":
                    root = insert(root, x);
                    break;
                case "delete":
                    root = delete(root, x);
                    break;
                case "has":
                    if (has(root, x)) {
                        System.out.println("t");
                    } else {
                        System.out.println("f");
                    }
                    break;
                case "next":
                    printNode(next(root, x));
                    break;
                case "prev":
                    printNode(prev(root, x));
                    break;
            }
        }
    }

    static Node insert(Node node, int x) {
        if (node == null) {
            return new Node(x);
        }

        if (x < node.key) {
            node.left = insert(node.left, x);
        } else if (x > node.key) {
            node.right = insert(node.right, x);
        }

        return node;
    }

    static boolean has(Node node, int x) {
        while (node != null) {
            if (x == node.key) {
                return true;
            }

            if (x < node.key) {
                node = node.left;
            } else {
                node = node.right;
            }
        }

        return false;
    }

    static Node next(Node node, int x) {
        Node best = null;

        while (node != null) {
            if (node.key > x) {
                best = node;
                node = node.left;
            } else {
                node = node.right;
            }
        }

        return best;
    }

    static Node prev(Node node, int x) {
        Node best = null;

        while (node != null) {
            if (node.key < x) {
                best = node;
                node = node.right;
            } else {
                node = node.left;
            }
        }

        return best;
    }

    static Node delete(Node node, int x) {
        if (node == null) {
            return null;
        }

        if (x < node.key) {
            node.left = delete(node.left, x);
        } else if (x > node.key) {
            node.right = delete(node.right, x);
        } else {
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }

            Node smallest = node.right;
            while (smallest.left != null) {
                smallest = smallest.left;
            }

            node.key = smallest.key;
            node.right = delete(node.right, smallest.key);
        }

        return node;
    }

    static void printNode(Node node) {
        if (node == null) {
            System.out.println("none");
        } else {
            System.out.println(node.key);
        }
    }
}