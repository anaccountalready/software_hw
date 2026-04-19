describe('Login Page Test', () => {
  it('Visits the login page and logs in with manual captcha input', () => {
    // 访问登录页面
    cy.visit('http://localhost/approve/register_company')

    // 等待验证码加载完成
    cy.wait(2000) // 等待2秒，可以根据实际情况调整等待时间
    cy.pause();
    // 点击登录按钮
    cy.get('button').contains('登 录').click()

    cy.wait(3000) // 等待2秒，可以根据实际情况调整等待时间
    //开始公司的信息管理
    // 选择公司名称为 "公司3" 的复选框
    cy.contains('公司4')
      .parents('tr')
      .find('.el-checkbox__input')
      .click();
    cy.wait(2000) // 等待2秒，可以根据实际情况调整等待时间
    // 点击批准按钮
    cy.contains('批准').click();
    cy.wait(3000) // 等待2秒，可以根据实际情况调整等待时间
    // 等待确认对话框出现
    //cy.contains('确 定', { timeout: 10000 }).should('be.visible').click({ force: true });
    //cy.get('.el-dialog').contains('取 消').click();
    cy.pause();
    //手动点击确认或取消

    cy.contains('公司')
      .parents('tr')
      .find('.el-checkbox__input')
      .click();
    cy.wait(2000) // 等待2秒，可以根据实际情况调整等待时间
    cy.contains('拒绝').click();
    cy.wait(3000) // 等待2秒，可以根据实际情况调整等待时间
    cy.contains('确 定').click({ force: true });
    cy.pause();
    //手动点击确认或取消


  })
})
