// sub_332370 at 0x332370, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332370()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_332430:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    x0 = *(void*)(x0);
    x0 = *(void*)(x0 + 8);
    stack_38 = x0;
    stack_30 = xzr;
    x0 = 2;
    stack_8 = w0;
    x0 += 0x478;
    x1 = sp + 0x30;
    stack_10[0] = x0; stack_10[1] = x1;
    x0 = 8;
    sub_36c890(w0);
    x0 = &sub_332450;
    stack_40 = x0;
    x0 = stack_38;
    x1 = stack_68;
    stack_48[0] = x0; stack_48[1] = x1;
    x0 = sub_347360(sp + 0x40);
    stack_2c = w0;
    x0 = 2;
    stack_8 = w0;
    x0 = sp + 0x30;
    stack_10[0] = x0; stack_10[1] = xzr;
    x0 = 8;
    sub_36c890(w0);
    x0 = stack_2c;
    if (w0 != 0) {
        sub_365130("RCH64EM_TILEPROEM_56800EXEM_VISIUM SHN_LOPROCSHN_COMMONSHN_XINDEXSHT_SYMTABSHT_STRTABSHT_NOBITSSHT_DYNSYMSHT_LOPROCSHT_H...", 9);
        goto label_332430;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

