package com.societyapp.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.messaging.FirebaseMessaging;
import com.societyapp.data.database.dao.PaymentDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
  private final Provider<PaymentDao> paymentDaoProvider;

  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<FirebaseMessaging> fcmProvider;

  public PaymentRepositoryImpl_Factory(Provider<PaymentDao> paymentDaoProvider,
      Provider<FirebaseFirestore> firestoreProvider, Provider<FirebaseMessaging> fcmProvider) {
    this.paymentDaoProvider = paymentDaoProvider;
    this.firestoreProvider = firestoreProvider;
    this.fcmProvider = fcmProvider;
  }

  @Override
  public PaymentRepositoryImpl get() {
    return newInstance(paymentDaoProvider.get(), firestoreProvider.get(), fcmProvider.get());
  }

  public static PaymentRepositoryImpl_Factory create(Provider<PaymentDao> paymentDaoProvider,
      Provider<FirebaseFirestore> firestoreProvider, Provider<FirebaseMessaging> fcmProvider) {
    return new PaymentRepositoryImpl_Factory(paymentDaoProvider, firestoreProvider, fcmProvider);
  }

  public static PaymentRepositoryImpl newInstance(PaymentDao paymentDao,
      FirebaseFirestore firestore, FirebaseMessaging fcm) {
    return new PaymentRepositoryImpl(paymentDao, firestore, fcm);
  }
}
