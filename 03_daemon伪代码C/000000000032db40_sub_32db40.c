// sub_32db40 at 0x32db40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32db40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32dbc8:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_32db6c:
    x3 += 0xb0;
label_32db84:
    x2 += 0xb98;
    x0 = sub_30e2d0(x3, xzr);
    x3 = stack_38;
    *(void*)(x0 + 16) = x3;
    x3 = stack_40;
    *(void*)(x0 + 0x28) = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    stack_40 = x1;
    __asm("lsl x3, x1, #0x3");
    if (x0 != 1) {
        x4 = x0 - 2;
        if (x4 > 1 /* unsigned */) {
            sub_365130("", 0x1b);
            goto label_32dbc8;
        } else {
            x3 += 0x40;
        }
    } else {
        goto label_32db6c;
    }
    goto label_32db84;
}

