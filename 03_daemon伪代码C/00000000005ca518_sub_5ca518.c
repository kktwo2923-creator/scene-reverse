// sub_5ca518 at 0x5ca518, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5ca518(int64_t x0, int64_t x1)
{
    stack_60[0] = x24; stack_60[1] = x23;
    stack_70[0] = x22; stack_70[1] = x21;
    stack_80[0] = x20; stack_80[1] = x19;
    x20 = x0;
    x19 = x1;
    w22 = 0xf4240;
    sub_5cb5c0(sp + 8);
    sub_5cb5d0(sp + 8, 1);
    w23 = 0x14;
    w24 = 0xf4240;
    while (true) {
        x0 = sub_5cb5e0(sp, sp + 8, x20, x19);
        w21 = w0;
        if (w0 != 11) {
            break;
        } else {
            var_10[0] = xzr; var_10[1] = x24;
            sub_5cb5f0(x29 - 16, xzr);
            x23 -= 1;
            x24 += x22;
            if (x23 != 0) {
                continue;
            } else {
                goto label_5ca59c;
            }
            break;
        }
        break;
    }
label_5ca5c8:
    if (w21 != 0) {
label_5ca59c:
        x8 = *(uint64_t*)0x696d08;
        x19 = *(void*)(x8);
        x0 = sub_5cb600(w21);
        sub_5cb610(x19, "(*TypeAssertionError).Erro", x0);
        sub_5cb580();
        goto label_5ca5c8;
    }
    x20 = stack_80[0]; x19 = stack_80[1];
    x22 = stack_70[0]; x21 = stack_70[1];
    x24 = stack_60[0]; x23 = stack_60[1];
    return x0;
}

