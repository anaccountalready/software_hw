describe('Login Page Test', () => {
  it('Visits the login page and logs in with manual captcha input', () => {
    // 访问登录页面
    cy.visit('http://localhost/user/seeker')

    // 等待验证码加载完成
    cy.wait(2000) // 等待2秒，可以根据实际情况调整等待时间
    cy.pause();
    // 点击登录按钮
    cy.get('button').contains('登 录').click()


    //求职者的搜索和添加
      // 填写表单输入
      cy.get('[placeholder="请输入要搜索的求职者电话"]').type('13876543210')
      cy.get('[placeholder="请输入要搜索的求职者姓名"]').type('王小花')
      // 根据需要添加更多输入

      // 触发表单提交
      cy.contains('搜索').click()

    cy.wait(2000) // 等待2秒，可以根据实际情况调整等待时间
      // 点击新增按钮
      cy.contains('新增').click()
      cy.get('[placeholder="请输入求职者电话"]').type('9876543210');
      cy.get('[placeholder="请输入求职者密码"]').type('newpassword')
      cy.get('[placeholder="请输入求职者姓名"]').type('test_admin_add_seeker')
      cy.get('[placeholder="请输入求职者邮箱"]').type('1qq.com')
      cy.get('[placeholder="请输入求职者性别"]').type('女')

      /// 选择求职者出生年月
    cy.get('[placeholder="请选择求职者出生年月"]').click(); // 确保使用正确的选择器
    cy.get('.el-picker-panel__body').should('be.visible'); // 确保日期选择器面板可见

    // 选择具体的日期，例如1990-01-01
    cy.get('.el-date-picker__header-label').contains('2024').click(); // 选择年份
    cy.get('.el-year-table td').contains('2024').click(); // 确认年份
    cy.get('.el-month-table td').contains('六月').click(); // 选择月份
    cy.get('.el-date-table td').contains('30').click(); // 选择日期
      //cy.get('[placeholder="请选择求职者出生年月"]').type('女')

      cy.get('[placeholder="请输入身份：是否为应届生"]').type('是')

// 提交表单
    cy.contains('确 定').click()


      cy.pause();



  })
})
