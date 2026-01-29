package com.ontariotechu.sofe3980U;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Unit test for Binary class.
 */
public class BinaryTest
{
    /**
     * Test the constructor with a valid binary value
     */
    @Test
    public void normalConstructor()
    {
        Binary binary = new Binary("1001001");
        assertTrue(binary.getValue().equals("1001001"));
    }

    /**
     * Test the constructor with invalid digits
     */
    @Test
    public void constructorWithInvalidDigits()
    {
        Binary binary = new Binary("1001001211");
        assertTrue(binary.getValue().equals("0"));
    }

    /**
     * Test the constructor with alphabetic characters
     */
    @Test
    public void constructorWithInvalidChars()
    {
        Binary binary = new Binary("1001001A");
        assertTrue(binary.getValue().equals("0"));
    }

    /**
     * Test the constructor with a negative sign
     */
    @Test
    public void constructorWithNegativeSign()
    {
        Binary binary = new Binary("-1001001");
        assertTrue(binary.getValue().equals("0"));
    }

    /**
     * Test constructor with zero leading value
     */
    @Test
    public void constructorWithZeroTailing()
    {
        Binary binary = new Binary("00001001");
        assertTrue(binary.getValue().equals("1001"));
    }

    /**
     * Test constructor with empty string
     */
    @Test
    public void constructorEmptyString()
    {
        Binary binary = new Binary("");
        assertTrue(binary.getValue().equals("0"));
    }

    /**
     * Test add with same-length binaries
     */
    @Test
    public void add()
    {
        Binary binary1 = new Binary("1000");
        Binary binary2 = new Binary("1111");
        Binary binary3 = Binary.add(binary1, binary2);
        assertTrue(binary3.getValue().equals("10111"));
    }

    /**
     * Test add when first binary is longer
     */
    @Test
    public void add2()
    {
        Binary binary1 = new Binary("1010");
        Binary binary2 = new Binary("11");
        Binary binary3 = Binary.add(binary1, binary2);
        assertTrue(binary3.getValue().equals("1101"));
    }

    /**
     * Test add when second binary is longer
     */
    @Test
    public void add3()
    {
        Binary binary1 = new Binary("11");
        Binary binary2 = new Binary("1010");
        Binary binary3 = Binary.add(binary1, binary2);
        assertTrue(binary3.getValue().equals("1101"));
    }

    /**
     * Test add with zero
     */
    @Test
    public void add4()
    {
        Binary binary1 = new Binary("0");
        Binary binary2 = new Binary("1010");
        Binary binary3 = Binary.add(binary1, binary2);
        assertTrue(binary3.getValue().equals("1010"));
    }

    /**
     * Test add with two zeros
     */
    @Test
    public void add5()
    {
        Binary binary1 = new Binary("0");
        Binary binary2 = new Binary("0");
        Binary binary3 = Binary.add(binary1, binary2);
        assertTrue(binary3.getValue().equals("0"));
    }

    
    @Test
    public void orTest1()
    {
        Binary b1 = new Binary("1010");
        Binary b2 = new Binary("1100");
        Binary result = Binary.or(b1, b2);
        assertTrue(result.getValue().equals("1110"));
    }

    @Test
    public void orTest2()
    {
        Binary b1 = new Binary("0");
        Binary b2 = new Binary("1011");
        Binary result = Binary.or(b1, b2);
        assertTrue(result.getValue().equals("1011"));
    }

    @Test
    public void orTest3()
    {
        Binary b1 = new Binary("111");
        Binary b2 = new Binary("000");
        Binary result = Binary.or(b1, b2);
        assertTrue(result.getValue().equals("111"));
    }

    @Test
    public void andTest1()
    {
        Binary b1 = new Binary("1010");
        Binary b2 = new Binary("1100");
        Binary result = Binary.and(b1, b2);
        assertTrue(result.getValue().equals("1000"));
    }

    @Test
    public void andTest2()
    {
        Binary b1 = new Binary("1111");
        Binary b2 = new Binary("0000");
        Binary result = Binary.and(b1, b2);
        assertTrue(result.getValue().equals("0"));
    }

    @Test
    public void andTest3()
    {
        Binary b1 = new Binary("111");
        Binary b2 = new Binary("111");
        Binary result = Binary.and(b1, b2);
        assertTrue(result.getValue().equals("111"));
    }

    @Test
    public void multiplyTest1()
    {
        Binary b1 = new Binary("10"); // 2
        Binary b2 = new Binary("11"); // 3
        Binary result = Binary.multiply(b1, b2);
        assertTrue(result.getValue().equals("110")); // 6
    }

    @Test
    public void multiplyTest2()
    {
        Binary b1 = new Binary("0");
        Binary b2 = new Binary("1011");
        Binary result = Binary.multiply(b1, b2);
        assertTrue(result.getValue().equals("0"));
    }

    @Test
    public void multiplyTest3()
    {
        Binary b1 = new Binary("1");
        Binary b2 = new Binary("101");
        Binary result = Binary.multiply(b1, b2);
        assertTrue(result.getValue().equals("101"));
    }
}