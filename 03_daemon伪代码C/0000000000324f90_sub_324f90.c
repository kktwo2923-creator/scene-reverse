// sub_324f90 at 0x324f90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_324f90()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32502c:
            sub_369af0(x0, x1, x2, x30);
            continue;
        }
    }
label_324fc0:
    x0 += 0xd60;
    sub_30b8d0(x0, x1, x2);
    x0 += 0xc40;
    sub_328700(x0, stack_20);
    x0 += 0xc50;
    sub_3287a0(x0, stack_20);
    x0 += 0xd60;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x26 + 8);
    x3 = *(void*)(x2 + 16);
    x4 += 0xc40;
    if (x3 != x4) {
        sub_365130("", 0x24);
        goto label_32502c;
    }
    goto label_324fc0;
}

