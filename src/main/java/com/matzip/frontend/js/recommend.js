new Vue({
    el: '#app',
    data: {
        weights: {
            taste: 3,
            cost: 3,
            amount: 3,
            distance: 3
        },
        recommended: null,
        message:''
    },
    methods: {
        getRecommendation() {
            this.message = '최적의 맛집을 찾는 중...';
            this.recommended = null;

            // Send a GET request with the weights as query parameters
            apiClient.get('/restaurants/recommend', {
                params: {
                    wTaste: this.weights.taste,
                    wCost: this.weights.cost,
                    wAmount: this.weights.amount,
                    wDistance: this.weights.distance
                }
            })
            .then(response => {
                this.recommended = response.data;
                this.message = '';
            })
            .catch(error => {
                this.message = '추천 맛집을 찾지 못했습니다. ' + error.message;
            });

        }
    }
});