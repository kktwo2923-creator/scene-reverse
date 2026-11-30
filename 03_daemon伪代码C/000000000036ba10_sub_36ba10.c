// sub_36ba10 at 0x36ba10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36ba10()
{
    stack_30 = x30;
    stack_8 = x29;
    x1 = stack_38;
    if (x1 != 0) {
        sub_36ce20();
        if (x28 == 0) {
            stack_18 = x28;
            (*x0)(&sub_36d380);
            x8 = *(void*)(x28 + 0x30);
            x3 = *(void*)(x8);
            x0 = sp;
            *(void*)(x3 + 0x38) = x0;
            *(void*)(x3 + 0x60) = x29;
        } else {
            x8 = *(void*)(x28 + 0x30);
            stack_18 = x8;
        }
        x3 = *(void*)(x8);
        x4 = *(void*)(x3 + 0x38);
        x0 = sp;
        x28 = *(void*)(x8 + 0xb8);
        sub_36ce40(x0, x1, x2, x3, x4);
        x4 = *(void*)(x28 + 0x38);
        x5 = *(void*)(x28 + 0x40);
        *(void*)(x4 - 0x30) = x5;
        x5 = *(void*)(x28 + 0x60);
        x1 = stack_38;
        x2 = stack_40;
        x3 = stack_48;
        x0 = x4 - 0x30;
        (*x0)(&sub_36d200, x1, x2, x3, x4, x5);
        x5 = stack_0;
        x4 = sp;
        x4 += 0x30;
        x8 = *(void*)(x28 + 0x30);
        x28 = *(void*)(x8);
        sub_36ce40(x0, x1, x2, x3, x4, x5);
        x0 = *(void*)(x28 + 0x38);
        x4 = stack_10;
        *(void*)(x28 + 0x38) = x4;
        x6 = stack_18;
        if (x6 == 0) {
            x6 = *(uint64_t*)0x6a5a08;
            if (x6 == 0) {
label_36bb0c:
                (*x0)(&sub_36d390);
            } else {
                x6 = *(void*)(x6);
                if (x6 == 0) {
                    goto label_36bb0c;
                }
            }
        }
    } else {
        x28 = stack_40;
        goto label_36bb0c;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

