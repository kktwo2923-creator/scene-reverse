// sub_5ca310 at 0x5ca310, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5ca310(int64_t x0, int64_t x1, int64_t x2, int64_t x3, int64_t x4, int64_t x5, int64_t x6, int64_t x7)
{
    stack_140[0] = x20; stack_140[1] = x19;
    var_68[0] = x3; var_68[1] = x4;
    var_78[0] = x1; var_78[1] = x2;
    x19 = x0;
    var_58[0] = x5; var_58[1] = x6;
    stack_0[0] = 0; stack_0[1] = 0;
    x20 = *(uint64_t*)0x696d08;
    stack_20[0] = 0; stack_20[1] = 0;
    stack_40[0] = 0; stack_40[1] = 0;
    stack_60[0] = 0; stack_60[1] = 0;
    sub_5cb540("e/atomic.(*Uint8).Store", 13, 1, *(void*)(x20), x4, x5, x6, x7);
    x8 = x29 - 0x78;
    x9 = sp;
    x21 = x29 + 0x50;
    x22 = x8 + 0x38;
    x23 = x9 + 0x80;
    x24 = -0x7f00000038;
    var_20[0] = x21; var_20[1] = x22;
    var_10[0] = x23; var_10[1] = x24;
    0 = var_20[0]; 0 = var_20[1];
    var_40[0] = 0; var_40[1] = 0;
    sub_5cb550(*(void*)(x20), x19, x29 - 0x40);
    sub_5cb560(10, *(void*)(x20));
    var_20[0] = x21; var_20[1] = x22;
    var_10[0] = x23; var_10[1] = x24;
    0 = var_20[0]; 0 = var_20[1];
    var_40[0] = 0; var_40[1] = 0;
    sub_5cb570(7, "runtime/atomic.(*Uint32).Store", x19, x29 - 0x40);
    sub_5cb580();
}

