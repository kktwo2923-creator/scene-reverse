// sub_34db90 at 0x34db90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34db90()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34dcd8:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        }
    }
label_34dc78:
    x4 += 0xd40;
    x3 = x4 + (x3 << 7);
    sub_328700(x3 + 8, x2);
    x1 = stack_20;
    *(void*)(x1 + 0x28) = xzr;
    x0 += 0xd60;
    sub_3281b0(x0, x1, 1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(uint64_t*)0x6d8f78;
    x27 = *(void*)(x2);
    __asm("lsr x3, x0, #0x1a");
    if (x3 >= 0x400000 /* unsigned */) {
label_34dccc:
        sub_36bea0(0x400000);
        goto label_34dcd8;
    }
    x2 = *(void*)(x2 + (x3 << 3));
    x27 = *(void*)(x2);
    __asm("lsr x3, x0, #0xa");
    x3 &= 0xfff8;
    x2 = *(void*)(x2 + x3);
    x27 = *(void*)(x2);
    x3 = x2 + 0x63;
    w3 = *(void*)(x3);
    __asm("ubfx x3, x3, #0x0, #0x8");
    if (w3 != 2) {
label_34dcbc:
        sub_365130("", 0x21);
        goto label_34dccc;
    }
    stack_20 = x2;
    x3 = *(void*)(x2 + 0x28);
    if (x3 == 0) {
        __asm("ubfx x3, x1, #0x0, #0x8");
        if (x3 >= 4 /* unsigned */) {
label_34dcb8:
            sub_36bea0();
            goto label_34dcbc;
        } else {
            stack_38 = x0;
            stack_40 = w1;
            x4 += 0xd40;
            x3 = x4 + (x3 << 7);
            sub_3287a0(x3 + 8, x2);
            x0 = stack_38;
            w1 = stack_40;
            x2 = stack_20;
        }
    }
    x3 = *(void*)(x2 + 0x28);
    x4 = x0;
    *(void*)(x0) = x3;
    *(void*)(x2 + 0x28) = x4;
    w3 = *(void*)(x2 + 0x60);
    x4 = x3 - 1;
    *(void*)(x2 + 0x60) = w4;
    w4 = *(uint64_t*)0x6e5600;
    if (w4 == 0) {
        if (w3 == 1) {
            __asm("ubfx x3, x1, #0x0, #0x8");
            if (x3 >= 4 /* unsigned */) {
                sub_36bea0();
                goto label_34dcb8;
            } else {
                goto label_34dc78;
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

