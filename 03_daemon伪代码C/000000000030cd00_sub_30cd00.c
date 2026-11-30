// sub_30cd00 at 0x30cd00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30cd00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30ce30:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        }
    }
label_30cdd8:
    __asm("cset x3, eq");
    x1 = x2;
    x2 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    __asm("ubfx x2, x1, #0x0, #0x8");
    if (x2 >= 0x88 /* unsigned */) {
label_30ce24:
        sub_36bea0(0x88);
        goto label_30ce30;
    }
    stack_48 = x0;
    stack_50 = w1;
    stack_28 = x2;
    x1 = x0 + 0x30;
    stack_30 = x1;
    x0 = *(void*)(x1 + (x2 << 3));
    x0 = sub_30f860(x0);
    __asm("ubfx x1, x0, #0x0, #0x10");
    x2 = stack_20;
    w3 = *(void*)(x2 + 0x32);
    if (w1 == w3) {
        w2 = *(void*)(x2 + 0x60);
        if (w2 != w3) {
label_30ce14:
            sub_365130("", 0x31);
            goto label_30ce24;
        } else {
            stack_18 = w1;
            sub_310450(stack_48, stack_50, x2, w3);
            x2 = stack_28;
            x3 = stack_30;
            x0 = *(void*)(x3 + (x2 << 3));
            sub_30f860(x0);
            w1 = stack_18;
            w3 = stack_1c;
            x2 = stack_20;
        }
    }
    __asm("ubfx x4, x0, #0x0, #0x10");
    w5 = *(void*)(x2 + 0x32);
    if (w5 <= w4 /* unsigned */) {
label_30ce04:
        sub_365130("o free spaceruntime: out of memory/gc/scan/globals:bytes/gc/heap/frees:objectsscanstack - bad statusheadTailIndex overfl...", 0x16);
        goto label_30ce14;
    }
    __asm("ubfx x4, x0, #0x0, #0x10");
    x5 = *(void*)(x2 + 0x68);
    w6 = *(void*)(x2 + 0x60);
    x6 += 1;
    __asm("ubfx x7, x6, #0x0, #0x10");
    x8 = *(void*)(x2 + 0x18);
    x0 = x5 * x4;
    *(void*)(x2 + 0x60) = w6;
    w4 = *(void*)(x2 + 0x32);
    if (w4 < w7 /* unsigned */) {
        sub_365130("", 0x17);
        goto label_30ce04;
    }
    goto label_30cdd8;
}

