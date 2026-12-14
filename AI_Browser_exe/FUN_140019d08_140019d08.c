// FUN_140019d08 @ 140019d08

void FUN_140019d08(longlong *param_1)

{
  bool bVar1;
  int *piVar2;
  undefined *puVar3;
  longlong local_f8 [17];
  undefined **local_70 [13];
  
  piVar2 = (int *)FUN_14001c8bc();
  bVar1 = FUN_14001c930(piVar2,0);
  if (bVar1) {
    FUN_140002e14(local_f8,1);
    FUN_1400012f0(local_f8,"Jvm(");
    FUN_140019e84(local_f8,param_1);
    FUN_1400012f0(local_f8,")::~Jvm()");
    puVar3 = FUN_14001c8bc();
    FUN_140006fb4((longlong)puVar3,0,
                  (undefined1 (*) [32])
                  L"s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\JvmLauncher.cpp",0x2b,
                  (undefined1 (*) [32])L"Jvm::~Jvm",(longlong)local_f8);
    FUN_140003a14((longlong)local_70);
    local_70[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_70);
  }
  FUN_140004ccc(param_1 + 10);
  FUN_140004ccc(param_1 + 7);
  FUN_140004ccc(param_1 + 4);
  FID_conflict__Tidy_deallocate(param_1);
  return;
}

