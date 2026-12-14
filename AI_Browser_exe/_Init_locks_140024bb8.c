// _Init_locks @ 140024bb8

/* Library Function - Single Match
    public: __cdecl std::_Init_locks::_Init_locks(void) __ptr64
   
   Library: Visual Studio 2019 Release */

_Init_locks * __thiscall std::_Init_locks::_Init_locks(_Init_locks *this)

{
  undefined4 *puVar1;
  
  LOCK();
  DAT_1400712d0 = DAT_1400712d0 + 1;
  UNLOCK();
  if (DAT_1400712d0 == 0) {
    puVar1 = (undefined4 *)&DAT_140072d90;
    do {
      FUN_1400263bc(puVar1);
      puVar1 = puVar1 + 10;
    } while (puVar1 != &DAT_140072ed0);
  }
  return this;
}

