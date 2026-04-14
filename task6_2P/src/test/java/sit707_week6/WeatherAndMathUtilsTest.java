package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {

	@Test
	public void testStudentIdentity() {
		String studentId = "s225031317";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "sandesh bhatt";
		Assert.assertNotNull("Student name is null", studentName);
	}

	@Test
	public void testEvenNumberIsEven() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(4));
	}

	@Test
	public void testOddNumberIsNotEven() {
		Assert.assertFalse(WeatherAndMathUtils.isEven(5));
	}

	@Test
	public void testCancelWeatherAdviceByDangerousWind() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 0.0));
	}

	@Test
	public void testCancelWeatherAdviceByDangerousRain() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(10.0, 6.1));
	}

	@Test
	public void testCancelWeatherAdviceByCombinedConcerningConditions() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(46.0, 4.1));
	}

	@Test
	public void testWarnWeatherAdviceByWindOnly() {
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(50.0, 2.0));
	}

	@Test
	public void testWarnWeatherAdviceByRainOnly() {
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(20.0, 5.0));
	}

	@Test
	public void testAllClearWeatherAdvice() {
		Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(20.0, 2.0));
	}

	@Test
	public void testOneIsPrime() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(1));
	}

	@Test
	public void testEvenNumberIsNotPrime() {
		Assert.assertFalse(WeatherAndMathUtils.isPrime(4));
	}

	@Test
	public void testOddPrimeNumber() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(5));
	}
}