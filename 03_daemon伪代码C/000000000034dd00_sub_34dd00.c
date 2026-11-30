// sub_34dd00 at 0x34dd00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34dd00()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_34ddd4:
            sub_36d420(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        }
    }
label_34dd24:
    stack_48 = x0;
    stack_50 = w1;
    stack_30 = x2;
    x1 += 0xd40;
    x0 = x1 + (x2 << 7);
    sub_30b8d0(x0);
    x0 = xzr;
    x1 = xzr;
    while (true) {
        stack_18 = x0;
        stack_20 = x1;
        if (x0 < 0x4000 /* unsigned */) {
            x0 = sub_34da20(stack_50);
            x1 = 0x800;
            w2 = stack_50;
            __asm("lsl x1, x1, x2");
            x3 = x0;
            x4 = stack_20;
            *(void*)(x0) = x4;
            x4 = stack_18;
            x0 = x4 + x1;
            x1 = x3;
            continue;
        } else {
            break;
        }
        break;
    }
    sub_30bda0(stack_28);
    x1 = stack_48;
    x27 = *(void*)(x1);
    x1 += 0x8b0;
    x2 = stack_30;
    x1 += (x2 << 4);
    x2 = stack_20;
    *(void*)(x1) = x2;
    x2 = stack_18;
    *(void*)(x1 + 8) = x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    __asm("ubfx x2, x1, #0x0, #0x8");
    if (x2 >= 4 /* unsigned */) {
        sub_36bea0();
        goto label_34ddd4;
    }
    goto label_34dd24;
}

