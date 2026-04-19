import "cypress-real-events/support";

describe('Login Page Test', () => {
  it('Visits the login page and logs in with manual captcha input', () => {
    // 访问登录页面
    cy.visit('http://localhost/approve/complaints')

    // 等待验证码加载完成
    cy.wait(2000) // 等待2秒，可以根据实际情况调整等待时间
    cy.pause();
    // 点击登录按钮
    cy.get('button').contains('登 录').click()

    cy.wait(3000) // 等待2秒，可以根据实际情况调整等待时间
    //开始公司的信息管理
    // 选择公司名称为 "公司3" 的复选框
    cy.contains('哈哈')
      .parents('tr')
      .find('.el-checkbox__input')
      .click();
    cy.wait(1000) // 等待2秒，可以根据实际情况调整等待时间

    cy.contains('删除').click();
    cy.pause()

    //这里手动点确认或取消


  })
})
