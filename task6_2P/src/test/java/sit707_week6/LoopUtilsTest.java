package sit707_week6;
import org.junit.Assert;
import org.junit.Test;

public class LoopUtilsTest {
	@Test
	public void testSumUpTo() {
		Assert.assertEquals(15, LoopUtils.sumUpTo(5)); // 1+2+3+4+5 = 15
	}

	@Test
	public void testSumUpToZero() {
		Assert.assertEquals(0, LoopUtils.sumUpTo(0));
	}

	@Test
	public void testCountEvenNumbers() {
		Assert.assertEquals(2, LoopUtils.countEvenNumbers(5)); // 2,4
	}

	@Test
	public void testCountEvenNumbersZero() {
		Assert.assertEquals(0, LoopUtils.countEvenNumbers(0));
	}
	
	@Test
	public void testSumUpToOne() {
		Assert.assertEquals(1, LoopUtils.sumUpTo(1));
	}

	@Test
	public void testCountEvenNumbersSix() {
		Assert.assertEquals(3, LoopUtils.countEvenNumbers(6)); // 2,4,6
	}
}
