
package com.example.money_lite

class Debt : PeopleActivity() {

    override val isDebt = true

    override val layoutRes = R.layout.iii_debt

    override val editButtonId = R.id.d_b_edit

    override val cancelButtonId = R.id.d_b_cancel
}
