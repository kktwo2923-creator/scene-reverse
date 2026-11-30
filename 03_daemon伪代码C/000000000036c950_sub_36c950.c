// sub_36c950 at 0x36c950, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36c950(int64_t x0)
{
    stack_c0 = x30;
    stack_8 = x29;
    stack_20[0] = x19; stack_20[1] = x20;
    stack_30[0] = x21; stack_30[1] = x22;
    stack_40[0] = x23; stack_40[1] = x24;
    stack_50[0] = x25; stack_50[1] = x26;
    stack_60[0] = x27; stack_60[1] = x28;
    stack_70[0] = 0; stack_70[1] = 0;
    stack_80[0] = 0; stack_80[1] = 0;
    stack_90[0] = 0; stack_90[1] = 0;
    stack_a0[0] = 0; stack_a0[1] = 0;
    stack_8 = w0;
    w0 = *(uint64_t*)0x697346;
    if (x0 != 0) {
        sub_36ce20();
    }
    (*x3)(stack_8, x1, x2, &sub_34b8b0);
    x19 = stack_20[0]; x20 = stack_20[1];
    x21 = stack_30[0]; x22 = stack_30[1];
    x23 = stack_40[0]; x24 = stack_40[1];
    x25 = stack_50[0]; x26 = stack_50[1];
    x27 = stack_60[0]; x28 = stack_60[1];
    0 = stack_70[0]; 0 = stack_70[1];
    0 = stack_80[0]; 0 = stack_80[1];
    0 = stack_90[0]; 0 = stack_90[1];
    0 = stack_a0[0]; 0 = stack_a0[1];
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

