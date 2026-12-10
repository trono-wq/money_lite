
package com.example.money_lite

class Credit : PeopleActivity() {

    override val isDebt = false

    override val layoutRes = R.layout.iii_credit

    override val editButtonId = R.id.cr_b_edit

    override val cancelButtonId = R.id.cr_b_cancel
}
