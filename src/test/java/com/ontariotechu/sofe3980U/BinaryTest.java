package com.ontariotechu.sofe3980U;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Unit test for Binary class.
 */
public class BinaryTest 
{
    /**
     * Test The constructor with a valid binary vallue
     */
    @Test
    public void normalConstructor()
    {
		Binary binary=new Binary("1001001");
        assertTrue( binary.getValue().equals("1001001"));
    }
    /**
     * Test The constructor with an invalid binary value of out-of-range digits
     */
    @Test
    public void constructorWithInvalidDigits()
    {
		Binary binary=new Binary("1001001211");
        assertTrue( binary.getValue().equals("0"));
    }
    /**
     * Test The constructor with an invalid binary value of alphabetic characters
     */
    @Test
    public void constructorWithInvalidChars()
    {
		Binary binary=new Binary("1001001A");
        assertTrue( binary.getValue().equals("0"));
    }
    /**
     * Test The constructor with an invalid binary value that has a sign
     */
    @Test
    public void constructorWithNegativeSign()
    {
		Binary binary=new Binary("-1001001");
        assertTrue( binary.getValue().equals("0"));
    }
    /**
     * T	est The constructor with a zero tailing valid binary value
     */
    @Test
    public void constructorWithZeroTailing()
    {
		Binary binary=new Binary("00001001");
        assertTrue( binary.getValue().equals("1001"));
    }
    /**
     * Test The constructor with an empty string
     */
    @Test
    public void constructorEmptyString()
    {
		Binary binary=new Binary("");
        assertTrue( binary.getValue().equals("0"));
    }
	/**
     * Test The add functions with two binary numbers of the same length
     */
    @Test
    public void add()
    {
		Binary binary1=new Binary("1000");
		Binary binary2=new Binary("1111");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("10111"));
    }
	/**
     * Test The add functions with two binary numbers, the length of the first argument is less than the second
     */
    @Test
    public void add2()
    {
		Binary binary1=new Binary("1010");
		Binary binary2=new Binary("11");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("1101"));
    }
	/**
     * Test The add functions with two binary numbers, the length of the first argument is greater than the second
     */
    @Test
    public void add3()
    {
		Binary binary1=new Binary("11");
		Binary binary2=new Binary("1010");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("1101"));
    }
	/**
     * Test The add functions with a binary numbers with zero
     */
    @Test
    public void add4()
    {
		Binary binary1=new Binary("0");
		Binary binary2=new Binary("1010");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("1010"));
    }
	/**
     * Test The add functions with two zeros
     */
    @Test
    public void add5()
    {
		Binary binary1=new Binary("0");
		Binary binary2=new Binary("0");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("0"));
    }

    // Test Cases for OR

    // Test Case Simple
    @Test
    public void testOrSimple() {
        Binary a = new Binary("1010");
        Binary b = new Binary("0101");
        assertEquals("1111", Binary.or(a, b).getValue());
    }

    @Test
    public void testOrZero() {
        Binary a = new Binary("0");
        Binary b = new Binary("0");
        assertEquals("0", Binary.or(a, b).getValue());
    }

    @Test
    public void testOrDifferentLength() {
        Binary a = new Binary("10");
        Binary b = new Binary("1101");
        assertEquals("1111", Binary.or(a, b).getValue());
    }

    // Test Cases for AND
    @Test
    public void testAndSimple() {
        Binary a = new Binary("1100");
        Binary b = new Binary("1010");
        assertEquals("1000", Binary.and(a, b).getValue());
    }

    @Test
    public void testAndZero() {
        Binary a = new Binary("101");
        Binary b = new Binary("00");
        assertEquals("0", Binary.and(a, b).getValue());
    }

    @Test
    public void testAndDifferentLength() {
        Binary a = new Binary("0001");
        Binary b = new Binary("1101");
        assertEquals("1", Binary.and(a, b).getValue());
    }

    // Test cases for Multiply
     @Test
    public void testMultiplySimple() {
        Binary a = new Binary("10");
        Binary b = new Binary("11");
        assertEquals("110", Binary.multiply(a, b).getValue());
    }

    @Test
    public void testMultiplyZero() {
        Binary a = new Binary("101");
        Binary b = new Binary("0");
        assertEquals("0", Binary.multiply(a, b).getValue());
    }

    @Test
    public void testMultiplyOne() {
        Binary a = new Binary("101");
        Binary b = new Binary("1");
        assertEquals("101", Binary.multiply(a, b).getValue());
    }
}

// Testing does not make it work
