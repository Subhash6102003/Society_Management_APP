package com.societyapp.features.payment.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class PaymentRepositoryImpl_Factory implements Factory<PaymentRepositoryImpl> {
  @Override
  public PaymentRepositoryImpl get() {
    return newInstance();
  }

  public static PaymentRepositoryImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static PaymentRepositoryImpl newInstance() {
    return new PaymentRepositoryImpl();
  }

  private static final class InstanceHolder {
    private static final PaymentRepositoryImpl_Factory INSTANCE = new PaymentRepositoryImpl_Factory();
  }
}
