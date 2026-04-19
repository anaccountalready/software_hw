describe('Login Page Test', () => {
  it('Visits the login page and logs in with manual captcha input', () => {
    // 访问登录页面
    cy.visit('http://localhost/form/job_seeker_relation')

    // 等待验证码加载完成
    cy.wait(2000) // 等待2秒，可以根据实际情况调整等待时间
    cy.pause();
    // 点击登录按钮
    cy.get('button').contains('登 录').click()

    cy.wait(3000) // 等待2秒，可以根据实际情况调整等待时间

    cy.contains('td', '18') // 确保在单元格中查找
      .closest('tr') // 找到最近的父行
      .find('.el-checkbox__input') // 查找复选框
      .click();

    cy.wait(2000) // 等待2秒，可以根据实际情况调整等待时间
    // 点击批准按钮
    cy.contains('修改').click();
    cy.wait(3000) // 等待2秒，可以根据实际情况调整等待时间

    cy.pause();
    //手动点击确认或取消



  })
})
