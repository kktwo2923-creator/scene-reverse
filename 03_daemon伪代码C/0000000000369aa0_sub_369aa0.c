// sub_369aa0 at 0x369aa0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_369aa0(int64_t x0)
{
    stack_10 = x30;
    stack_8 = x29;
    x26 = x0;
    x28 += 0x640;
    sub_36ce40(x0, *(void*)(x28 + 0x30));
    *(uint64_t*)0x6bb670 = x1;
    *(void*)(x1) = x28;
    x1 = *(uint64_t*)0x6bb648;
    x1 -= 0x20;
    (*x0)(*(void*)(x26));
    sub_36bb90();
    __halt(); /* stops here */
}

