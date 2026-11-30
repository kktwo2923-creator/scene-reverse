// sub_32dcc0 at 0x32dcc0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32dcc0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32dd18:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_32dce8:
    x1 = *(void*)(x0 + 0x28);
    __asm("lsl x1, x1, #0x3");
    x1 += 0x30;
    x0 += x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 16);
    x2 |= 1;
    if (x2 != 3) {
        sub_365130("t.bpruntime: double waitforcegc: phase errorgopark: bad g statusgo of nil func valueselectgo: bad wakeupsemaRoot rotateR...", 0x14);
        goto label_32dd18;
    }
    goto label_32dce8;
}

