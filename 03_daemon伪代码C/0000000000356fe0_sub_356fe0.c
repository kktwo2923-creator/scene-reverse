// sub_356fe0 at 0x356fe0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_356fe0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35703c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    *(void*)(x0 + 16) = xzr;
    w2 = *(void*)(x0 + 0x59);
    if ((w2 & 3) == 0) {
        x2 = *(void*)(x0 + 0x48);
        x3 = *(void*)(x0 + 0x28);
        x2 = *(void*)(x2 + 0x80);
        if (x2 != x3) {
            sub_365130("rnel/fpsgo/common/fpsgo_enable跟踪目标已满（最多 %d 个）[ThreadRunWatch] clear wa", 0x23);
            goto label_35703c;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

