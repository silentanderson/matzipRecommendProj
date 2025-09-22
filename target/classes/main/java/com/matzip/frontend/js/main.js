
new Vue({
    el: '#app',
    data: {
        restaurantName: '임시식당',
        tasteScore: 3,
        costScore: 3,
        amountScore: 3,
        distance: 200,
        message: ''
    },
    methods: {
        saveRestaurant() {
            if (this.restaurantName.trim() === '') {
                this.message = 'Please enter a name.';
                return;
            }
            const payload = {
                name: this.restaurantName,
                tasteScore: this.tasteScore,
                costScore: this.costScore,
                amountScore: this.amountScore,
                discount: this.discount
            };

            // This uses the 'apiClient' that was defined in apiClient.js
            apiClient.post('/restaurants/simple', payload)
                .then(response => {
                    this.message = `Saved restaurantName: ${response.data.name} Taste: ${response.data.tasteScore} Cost: ${response.data.costScore} amount: ${response.data.amountScore} distance: ${response.data.distance}`;
                    this.restaurantName = '';
                })
                .catch(error => {
                    this.message = `Error: Could not save. ${error.message}`;
                });
        }

    }
})