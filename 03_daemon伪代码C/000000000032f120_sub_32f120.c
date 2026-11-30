// sub_32f120 at 0x32f120, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32f120()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32f17c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_32f144:
    x4 += 0x340;
    sub_32f190(x0, xzr, xzr, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x5 = *(void*)(x28 + 0x30);
    x5 = *(void*)(x5 + 0xd0);
    if (x5 == 0) {
        sub_365130("q发现多个分享, 需要指定具体来源:\n空间检查: %s 可用 %s, 需求 %s, 通过\nreplacement map %s not found in CollectionSpecuser data too short: have %d,...", 0x2c);
        goto label_32f17c;
    }
    goto label_32f144;
}

