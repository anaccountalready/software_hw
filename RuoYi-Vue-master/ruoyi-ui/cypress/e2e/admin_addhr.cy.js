describe('Login Page Test', () => {
  it('Visits the login page and logs in with manual captcha input', () => {
    // 访问登录页面
    cy.visit('http://localhost/user/hr')

    // 等待验证码加载完成
    cy.wait(2000) // 等待2秒，可以根据实际情况调整等待时间
    cy.pause();
    // 点击登录按钮
    cy.get('button').contains('登 录').click()


    //开始hr的信息管理
    cy.get('[placeholder="请输入搜索的担任的职务"]').type('人事主管')
    cy.contains('搜索').click()
    cy.wait(5000);

    cy.contains('新增').click()
    cy.get('[placeholder="请输入电话号码"]').type('123');
    cy.get('[placeholder="请输入密码"]').type('newpassword')
    cy.get('[placeholder="请输入姓名"]').type('test_admin_add_hr')
    cy.get('[placeholder="请输入所属公司"]').type('1')
    cy.get('[placeholder="请输入担任的职务"]').type('人事主管')
    cy.contains('确 定').click()
    //cy.pause();



  })
})
