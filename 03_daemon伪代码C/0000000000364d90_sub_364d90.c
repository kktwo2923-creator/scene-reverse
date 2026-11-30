// sub_364d90 at 0x364d90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_364d90()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
label_364f50:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_364e20:
    x3 = sp + 0x28;
    *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
    *(void*)(x3 + 16)[0] = xzr; *(void*)(x3 + 16)[1] = xzr;
    *(void*)(x3 + 0x20)[0] = xzr; *(void*)(x3 + 0x20)[1] = xzr;
    *(void*)(x3 + 0x30)[0] = xzr; *(void*)(x3 + 0x30)[1] = xzr;
    *(void*)(x3 + 0x40)[0] = xzr; *(void*)(x3 + 0x40)[1] = xzr;
    *(void*)(x3 + 0x50)[0] = xzr; *(void*)(x3 + 0x50)[1] = xzr;
    *(void*)(x3 + 0x60) = xzr;
    stack_28[0] = x0; stack_28[1] = x1;
    x4 = sp + 0xa0;
    stack_88 = x4;
    w4 = *(uint64_t*)0x6e55b0;
    if (((w4 >> 0) & 1) == 0) {
        x4 = 1;
        x5 += 0x618;
        while (true) {
            __asm("ldaxr w6, [x5]");
            x6 += x4;
            __asm("stlxr w27, w6, [x5]");
            if (x27 == 0) break;
        }
    } else {
        x4 = 1;
        x5 += 0x618;
        __asm("ldaddal w4, w6, [x5]");
        x6 += x4;
    }
    sub_333aa0(x3, stack_0, sp + 0xa0);
    while (true) {
        sub_333c00(sp + 0x28);
        if (((w1 >> 0) & 1) != 0) {
            x26 = x0;
            (*x1)(x0, *(void*)(x0));
            continue;
        } else {
            break;
        }
        break;
    }
    w1 = *(uint64_t*)0x6bd530;
    if (((w1 >> 0) & 1) != 0) {
        sub_368520(xzr);
    }
    sub_3348b0(sp + 0x28);
    x1 = xzr;
    *(void*)(x1) = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_a0 = x30;
    stack_8 = x29;
    stack_a8 = x0;
    stack_b0 = x1;
    if (x0 == 0) {
        x3 += 0x120;
        w3 = *(uint64_t*)0x6e6120;
        if (w3 == 1) {
            stack_a8 = x0;
            sub_347490(*(uint64_t*)0x6a5890, x1);
            x0 = stack_a8;
            x1 = stack_b0;
        } else {
            x0 += 0xd60;
            x1 = sp + 0x20;
        }
    }
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3 + 0xb8);
    if (x28 != x4) {
label_364f38:
        sub_308d30();
        sub_365130("", 0x15);
        goto label_364f50;
    }
    x4 = *(void*)(x3 + 0xf0);
    if (w4 != 0) {
label_364f24:
        sub_308d30();
        sub_365130("panic during malloc", 0x13);
        goto label_364f38;
    }
    x4 = *(void*)(x3 + 0x100);
    if (x4 != 0) {
label_364f00:
        stack_90 = x28;
        sub_308d30();
        x2 = stack_90;
        x2 = *(void*)(x2 + 0x30);
        x27 = *(void*)(x2);
        sub_365130("", 0x17);
        goto label_364f24;
    }
    x3 = *(void*)(x3 + 0x108);
    if (w3 != 0) {
        sub_308d30();
        sub_365130("panic holding locksmissing deferreturnunexpected gp.paramunexpected g status_cgo_setenv missingbad runtime·mstartm not f...", 0x13);
        goto label_364f00;
    }
    goto label_364e20;
}

