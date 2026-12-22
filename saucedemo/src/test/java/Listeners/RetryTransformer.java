package Listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.annotations.ITestAnnotation;
import org.testng.IAnnotationTransformer;

public class RetryTransformer implements IAnnotationTransformer {
	
	@Override
	public void transform(ITestAnnotation annotation,Class testClass, Constructor constructor, Method method) {
		System.out.println("RetryTransformer loaded for :"+method.getName());
		annotation.setRetryAnalyzer(RetryAnalyzer.class);
	}

}
