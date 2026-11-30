// sub_36c7b0 at 0x36c7b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36c7b0()
{
    stack_30 = x30;
    stack_8 = x29;
    x20 = sp;
    x1 = sp;
    x21 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x21 + 0x388);
    x3 = *(void*)(x21 + 0x380);
    stack_8 = x2;
    stack_10 = x3;
    x2 = sp + 0x30;
    *(void*)(x21 + 0x388) = x30;
    *(void*)(x21 + 0x380) = x2;
    x0 = *(void*)(x21 + 0xb8);
    if (x0 == x28) {
        x3 = *(void*)(x21);
        x1 = *(void*)(x3 + 0x38);
    }
    x1 -= 0x20;
    x1 &= -16;
    w0 = 1;
    x2 = *(uint64_t*)0x6e5980;
    if (x2 == 0) {
        x8 = 0x71;
        __asm("svc #0x0");
    } else {
        w22 = *(uint64_t*)0x697346;
        if (x22 != 0) {
label_36c844:
            (*x2)();
        } else {
            x22 = *(void*)(x21 + 0x48);
            if (x22 == 0) {
                goto label_36c844;
            } else {
                if (x22 == x28) {
                    goto label_36c844;
                } else {
                    x22 = *(void*)(x22);
                    *(void*)(x22) = x28;
                    (*x2)();
                    *(void*)(x22) = xzr;
                }
            }
        }
    }
    x3 = stack_0;
    x5 = stack_8;
    x1 = stack_10;
    *(void*)(x21 + 0x380) = x1;
    x1 = stack_8;
    *(void*)(x21 + 0x388) = x1;
    x4 = 0x3b9aca00;
    x3 *= x4;
    x3 += x5;
    stack_38 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

