package ad.resume


fun main() {

    fun payCard(transfer: Int, type: String = "МИР", credit: Int = 0) {

        val dayLimit = 150_000
        val monthLimit = 600_000
        val mastercardLimit = 75_000

        if (transfer > dayLimit || transfer + credit > monthLimit) {
            println("Операция отклонена")
        } else {
            when (type) {
                "МИР" -> println("Комиссия составила 0 рублей. Спасибо, что выбираете нас!")
                "VISA" -> {
                    var tax = 0.0075 * transfer
                    if (tax > 35) {
                        println("Ваша комиссия $tax рублей.")
                    } else {
                        println("Ваша комиссия 35 рублей.")
                    }
                }

                "MASTERCARD" -> {
                    if (credit + transfer <= mastercardLimit) {
                        println("Комиссия составила 0 рублей. Спасибо, что выбираете нас!")
                    } else {
                        if (credit < mastercardLimit) {
                            var tax = (transfer - (mastercardLimit - credit)) * 0.006 + 20
                            println("Ваша комиссия $tax рублей.")
                        } else {
                            var tax = transfer * 0.006 + 20
                            println("Ваша комиссия $tax рублей.")
                        }
                    }

                }
            }
        }
    }

    payCard(3000)
    payCard(150001)
    payCard(3000, credit = 600_000)
    payCard(3000, "VISA", 50000)
    payCard(3000, "MASTERCARD", 50000)

}
