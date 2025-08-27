package adt.bst;

import java.util.ArrayList;
import java.util.List;

import adt.bt.BTNode;

public class BSTImpl<T extends Comparable<T>> implements BST<T> {

	protected BSTNode<T> root;

	public BSTImpl() {
		root = new BSTNode<T>();
	}

	public BSTNode<T> getRoot() {
		return root;
	}

	@Override
	public boolean isEmpty() {
		return root.isEmpty();
	}

	@Override
	public int height() {
		return height(root);
	}

	private int height(BTNode<T> node){
		int result;
		if(node.isEmpty()) {
			result = -1;
		} else {
			result = Math.max(height(node.getLeft()), height(node.getRight())) + 1;
		}
		return result; 
	}

	@Override
	public BSTNode<T> search(T element) {
		return search(this.root, element);
	}

	//Corrigir
	private BSTNode<T> search(BSTNode<T> node, T element){
		T result = null;
		if(node.isEmpty()){
			result = null;
		}
		if(element.equals(node.getData())){
			result = node.getData();
		}
		if(element.compareTo(node.getData()) < 0){
			result = search(node.getLeft(), element);
		} else {
			result = search(node.getRight(), element);
		}
	}

	@Override
	public void insert(T element) {
		insert(this.root, element);
	}

	//Corrigir
	private void insert(BSTNode<T> node, T element){
		if(node.isEmpty()){
			node.setData(element);
			node.setLeft(null);
			node.setRight(null);
		} else {
			if(element.compareTo(node.getData()) < 0){
				insert(node.getLeft(), element);
			} else if(element.compareTo(node.getData()) > 0){
				insert(node.getRight(), element);
			}
		}
	}

	@Override
	public BSTNode<T> maximum() {
		return maximum(this.root);
	}

	private BSTNode<T> maximum(BSTNode<T> node){
		BSTNode<T> result = null;
		if(!node.isEmpty()){
			if(node.getRight().isEmpty()){
				result = node;
			} else {
				result = maximum((BSTNode<T>) node.getRight());
			}
		}
		return result;
	}

	@Override
	public BSTNode<T> minimum() {
		return minimum(this.root);
	}

	private BSTNode<T> minimum(BSTNode<T> node){
		BSTNode<T> result = null;
		if(!node.isEmpty()){
			if(node.getLeft().isEmpty()){
				result = node;
			} else {
				result = minimum((BSTNode<T>) node.getLeft());
			}		
		}
		return result;
	}

	@Override
	public BSTNode<T> sucessor(T element) {
		return sucessor(this.root, element);
	}

	private BSTNode<T> sucessor(BSTNode<T> node, T element){
	}

	@Override
	public BSTNode<T> predecessor(T element) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Not implemented yet!");
	}

	@Override
	public void remove(T element) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Not implemented yet!");
	}

	@Override
	public T[] preOrder() {
		ArrayList<T> array = new ArrayList<>();
		preOrder(array, this.root);
		return (T[]) array.toArray(new Comparable[0]);
	}

	private void preOrder(List<T> array, BTNode<T> node){
		if(!node.isEmpty()){
			array.add(node.getData());
			preOrder(array, node.getLeft());
			preOrder(array, node.getRight());
		}
	}

	@Override
	public T[] order() {
		ArrayList<T> array = new ArrayList<>();
		order(array, this.root);
		return (T[]) array.toArray(new Comparable[0]);
	}

	private void order(List<T> array, BTNode<T> node){
		if(!node.isEmpty()){
			preOrder(array, node.getLeft());
			array.add(node.getData());
			preOrder(array, node.getRight());
		}
	}

	@Override
	public T[] postOrder() {
		ArrayList<T> array = new ArrayList<>();
		postOrder(array, this.root);
		return (T[]) array.toArray(new Comparable[0]);	
	}

	private void postOrder(List<T> array, BTNode<T> node){
		if(!node.isEmpty()){
			preOrder(array, node.getLeft());
			preOrder(array, node.getRight());
			array.add(node.getData());
		}
	}

	/**
	 * This method is already implemented using recursion. You must understand
	 * how it work and use similar idea with the other methods.
	 */
	@Override
	public int size() {
		return size(root);
	}

	private int size(BSTNode<T> node) {
		int result = 0;
		// base case means doing nothing (return 0)
		if (!node.isEmpty()) { // indusctive case
			result = 1 + size((BSTNode<T>) node.getLeft())
					+ size((BSTNode<T>) node.getRight());
		}
		return result;
	}

}
