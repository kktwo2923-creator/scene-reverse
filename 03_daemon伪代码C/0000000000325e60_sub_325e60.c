// sub_325e60 at 0x325e60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_325e60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_325eb4:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_325e84:
    x0 += 0x8a8;
    sub_30af20(x0, x0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 16);
    if (x2 != 0) {
        sub_365130("mptybad use of bucket.mpbad use of bucket.bpruntime: double waitforcegc: phase errorgopark: bad g statusgo of nil func v...", 0x14);
        goto label_325eb4;
    }
    goto label_325e84;
}

