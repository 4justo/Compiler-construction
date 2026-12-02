// Output created by jacc on Wed Dec 02 10:25:09 EAT 2026


class ReviewCopyParser implements ReviewCopyTokens {
    private int yyss = 100;
    private int yytok;
    private int yysp = 0;
    private int[] yyst;
    protected int yyerrno = (-1);
    private Object[] yysv;
    private Object yyrv;

    public boolean parse() {
        int yyn = 0;
        yysp = 0;
        yyst = new int[yyss];
        yysv = new Object[yyss];
        yytok = (lexer.getToken()
                 );
    loop:
        for (;;) {
            switch (yyn) {
                case 0:
                    yyst[yysp] = 0;
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 19:
                    switch (yytok) {
                        case NUMBER:
                            yyn = 5;
                            continue;
                        case '(':
                            yyn = 6;
                            continue;
                    }
                    yyn = 41;
                    continue;

                case 1:
                    yyst[yysp] = 1;
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 20:
                    switch (yytok) {
                        case ENDINPUT:
                            yyn = 38;
                            continue;
                        case '+':
                            yyn = 7;
                            continue;
                        case '-':
                            yyn = 8;
                            continue;
                        case '/':
                            yyn = 9;
                            continue;
                    }
                    yyn = 41;
                    continue;

                case 2:
                    yyst[yysp] = 2;
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 21:
                    switch (yytok) {
                        case error:
                        case '(':
                        case NUMBER:
                        case '^':
                            yyn = 41;
                            continue;
                    }
                    yyn = yyr6();
                    continue;

                case 3:
                    yyst[yysp] = 3;
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 22:
                    switch (yytok) {
                        case NUMBER:
                        case '(':
                        case error:
                            yyn = 41;
                            continue;
                        case '^':
                            yyn = 10;
                            continue;
                    }
                    yyn = yyr8();
                    continue;

                case 4:
                    yyst[yysp] = 4;
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 23:
                    switch (yytok) {
                        case '(':
                        case error:
                        case NUMBER:
                        case '^':
                            yyn = 41;
                            continue;
                        case '*':
                            yyn = 11;
                            continue;
                    }
                    yyn = yyr4();
                    continue;

                case 5:
                    yyst[yysp] = 5;
                    yysv[yysp] = (lexer.getSemantic()
                                 );
                    yytok = (lexer.nextToken()
                            );
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 24:
                    switch (yytok) {
                        case '(':
                        case error:
                        case NUMBER:
                            yyn = 41;
                            continue;
                    }
                    yyn = yyr9();
                    continue;

                case 6:
                    yyst[yysp] = 6;
                    yysv[yysp] = (lexer.getSemantic()
                                 );
                    yytok = (lexer.nextToken()
                            );
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 25:
                    switch (yytok) {
                        case NUMBER:
                            yyn = 5;
                            continue;
                        case '(':
                            yyn = 6;
                            continue;
                    }
                    yyn = 41;
                    continue;

                case 7:
                    yyst[yysp] = 7;
                    yysv[yysp] = (lexer.getSemantic()
                                 );
                    yytok = (lexer.nextToken()
                            );
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 26:
                    switch (yytok) {
                        case NUMBER:
                            yyn = 5;
                            continue;
                        case '(':
                            yyn = 6;
                            continue;
                    }
                    yyn = 41;
                    continue;

                case 8:
                    yyst[yysp] = 8;
                    yysv[yysp] = (lexer.getSemantic()
                                 );
                    yytok = (lexer.nextToken()
                            );
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 27:
                    switch (yytok) {
                        case NUMBER:
                            yyn = 5;
                            continue;
                        case '(':
                            yyn = 6;
                            continue;
                    }
                    yyn = 41;
                    continue;

                case 9:
                    yyst[yysp] = 9;
                    yysv[yysp] = (lexer.getSemantic()
                                 );
                    yytok = (lexer.nextToken()
                            );
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 28:
                    switch (yytok) {
                        case NUMBER:
                            yyn = 5;
                            continue;
                        case '(':
                            yyn = 6;
                            continue;
                    }
                    yyn = 41;
                    continue;

                case 10:
                    yyst[yysp] = 10;
                    yysv[yysp] = (lexer.getSemantic()
                                 );
                    yytok = (lexer.nextToken()
                            );
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 29:
                    switch (yytok) {
                        case NUMBER:
                            yyn = 5;
                            continue;
                        case '(':
                            yyn = 6;
                            continue;
                    }
                    yyn = 41;
                    continue;

                case 11:
                    yyst[yysp] = 11;
                    yysv[yysp] = (lexer.getSemantic()
                                 );
                    yytok = (lexer.nextToken()
                            );
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 30:
                    switch (yytok) {
                        case NUMBER:
                            yyn = 5;
                            continue;
                        case '(':
                            yyn = 6;
                            continue;
                    }
                    yyn = 41;
                    continue;

                case 12:
                    yyst[yysp] = 12;
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 31:
                    switch (yytok) {
                        case '+':
                            yyn = 7;
                            continue;
                        case '-':
                            yyn = 8;
                            continue;
                        case '/':
                            yyn = 9;
                            continue;
                        case ')':
                            yyn = 18;
                            continue;
                    }
                    yyn = 41;
                    continue;

                case 13:
                    yyst[yysp] = 13;
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 32:
                    switch (yytok) {
                        case '(':
                        case error:
                        case NUMBER:
                        case '^':
                            yyn = 41;
                            continue;
                        case '*':
                            yyn = 11;
                            continue;
                    }
                    yyn = yyr1();
                    continue;

                case 14:
                    yyst[yysp] = 14;
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 33:
                    switch (yytok) {
                        case '(':
                        case error:
                        case NUMBER:
                        case '^':
                            yyn = 41;
                            continue;
                        case '*':
                            yyn = 11;
                            continue;
                    }
                    yyn = yyr2();
                    continue;

                case 15:
                    yyst[yysp] = 15;
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 34:
                    switch (yytok) {
                        case '(':
                        case error:
                        case NUMBER:
                        case '^':
                            yyn = 41;
                            continue;
                        case '*':
                            yyn = 11;
                            continue;
                    }
                    yyn = yyr3();
                    continue;

                case 16:
                    yyst[yysp] = 16;
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 35:
                    switch (yytok) {
                        case error:
                        case '(':
                        case NUMBER:
                        case '^':
                            yyn = 41;
                            continue;
                    }
                    yyn = yyr7();
                    continue;

                case 17:
                    yyst[yysp] = 17;
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 36:
                    switch (yytok) {
                        case error:
                        case '(':
                        case NUMBER:
                        case '^':
                            yyn = 41;
                            continue;
                    }
                    yyn = yyr5();
                    continue;

                case 18:
                    yyst[yysp] = 18;
                    yysv[yysp] = (lexer.getSemantic()
                                 );
                    yytok = (lexer.nextToken()
                            );
                    if (++yysp>=yyst.length) {
                        yyexpand();
                    }
                case 37:
                    switch (yytok) {
                        case '(':
                        case error:
                        case NUMBER:
                            yyn = 41;
                            continue;
                    }
                    yyn = yyr10();
                    continue;

                case 38:
                    return true;
                case 39:
                    yyerror("stack overflow");
                case 40:
                    return false;
                case 41:
                    yyerror("syntax error");
                    return false;
            }
        }
    }

    protected void yyexpand() {
        int[] newyyst = new int[2*yyst.length];
        Object[] newyysv = new Object[2*yyst.length];
        for (int i=0; i<yyst.length; i++) {
            newyyst[i] = yyst[i];
            newyysv[i] = yysv[i];
        }
        yyst = newyyst;
        yysv = newyysv;
    }

    private int yyr1() { // Expr : Expr '+' Term
        yysp -= 3;
        return yypExpr();
    }

    private int yyr2() { // Expr : Expr '-' Term
        yysp -= 3;
        return yypExpr();
    }

    private int yyr3() { // Expr : Expr '/' Term
        yysp -= 3;
        return yypExpr();
    }

    private int yyr4() { // Expr : Term
        yysp -= 1;
        return yypExpr();
    }

    private int yypExpr() {
        switch (yyst[yysp-1]) {
            case 0: return 1;
            default: return 12;
        }
    }

    private int yyr7() { // Power : Primary '^' Power
        yysp -= 3;
        return yypPower();
    }

    private int yyr8() { // Power : Primary
        yysp -= 1;
        return yypPower();
    }

    private int yypPower() {
        switch (yyst[yysp-1]) {
            case 11: return 17;
            case 10: return 16;
            default: return 2;
        }
    }

    private int yyr9() { // Primary : NUMBER
        yysp -= 1;
        return 3;
    }

    private int yyr10() { // Primary : '(' Expr ')'
        yysp -= 3;
        return 3;
    }

    private int yyr5() { // Term : Term '*' Power
        yysp -= 3;
        return yypTerm();
    }

    private int yyr6() { // Term : Power
        yysp -= 1;
        return yypTerm();
    }

    private int yypTerm() {
        switch (yyst[yysp-1]) {
            case 9: return 15;
            case 8: return 14;
            case 7: return 13;
            default: return 4;
        }
    }

    protected String[] yyerrmsgs = {
    };

}
