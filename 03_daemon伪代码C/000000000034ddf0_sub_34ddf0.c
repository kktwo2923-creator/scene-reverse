// sub_34ddf0 at 0x34ddf0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34ddf0()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_34ded0:
            sub_36d420(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        }
    }
label_34de18:
    stack_60 = w1;
    x1 = x0 + 0x8b0;
    x1 += (x2 << 4);
    stack_40 = x1;
    x1 = *(void*)(x1)[0]; x3 = *(void*)(x1)[1];
    stack_20 = x1;
    x1 += 0xd40;
    x0 = x1 + (x2 << 7);
    sub_30b8d0(x0, x1, x2, x3);
    x0 = stack_28;
    x1 = stack_20;
    while (true) {
        stack_28 = x0;
        if (x0 > 0x4000 /* unsigned */) {
            x2 = 0x800;
            w3 = stack_60;
            __asm("lsl x2, x2, x3");
            stack_30 = x2;
            x2 = *(void*)(x1);
            sub_34db90(x1, x3, x2);
            x2 = stack_28;
            x3 = stack_30;
            x0 = x2 - x3;
            x1 = stack_20;
            continue;
        } else {
            break;
        }
        break;
    }
    sub_30bda0(stack_38, x1);
    x1 = stack_20;
    x2 = stack_40;
    *(void*)(x2) = x1;
    x1 = stack_28;
    *(void*)(x2 + 8) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    __asm("ubfx x2, x1, #0x0, #0x8");
    if (x2 >= 4 /* unsigned */) {
        sub_36bea0();
        goto label_34ded0;
    }
    goto label_34de18;
}

