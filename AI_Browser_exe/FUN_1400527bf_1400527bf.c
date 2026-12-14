// FUN_1400527bf @ 1400527bf

void FUN_1400527bf(undefined8 param_1,longlong param_2)

{
  if ((*(uint *)(param_2 + 0xb0) & 1) != 0) {
    *(uint *)(param_2 + 0xb0) = *(uint *)(param_2 + 0xb0) & 0xfffffffe;
    std::_Locinfo::~_Locinfo((_Locinfo *)(param_2 + 0x20));
  }
  return;
}

