// sub_3111f0 at 0x3111f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3111f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31126c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_31121c:
    x4 += 0x120;
    x0 += 0xd60;
    x0 = sub_327020(x0, *(void*)(x4 + x3));
    if (x0 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        sub_30f480(x0);
        x0 = stack_20;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_30 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0);
    __asm("ubfx x3, x2, #0x1, #0x7");
    __asm("sxtb x3, w3");
    if (x3 >= 0x44 /* unsigned */) {
        sub_36bea0(0x44);
        goto label_31126c;
    }
    goto label_31121c;
}

