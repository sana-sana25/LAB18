package com.example.viewmodellivedatademoenrichi;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class CounterViewModel extends ViewModel {

    // MutableLiveData = modifiable uniquement dans le ViewModel
    private final MutableLiveData<Integer> countLiveData = new MutableLiveData<>();

    // Constructeur
    public CounterViewModel() {

        // Valeur initiale
        countLiveData.setValue(0);
    }

    // Incrémenter
    public void increment() {

        Integer current = countLiveData.getValue();

        if (current != null) {
            countLiveData.setValue(current + 1);
        }
    }

    // Décrémenter
    public void decrement() {

        Integer current = countLiveData.getValue();

        if (current != null) {
            countLiveData.setValue(current - 1);
        }
    }

    // Réinitialiser
    public void reset() {

        countLiveData.setValue(0);
    }

    // Bonus : mise à jour depuis un thread background
    public void incrementFromBackground() {

        new Thread(() -> {

            Integer current = countLiveData.getValue();

            if (current != null) {

                // postValue = thread-safe
                countLiveData.postValue(current + 1);
            }

        }).start();
    }

    // Exposition en lecture seule
    public LiveData<Integer> getCount() {

        return countLiveData;
    }
}