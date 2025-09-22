package com.example

import scalasql.dialects.PostgresDialect.*
import scalasql.simple.{*, given}

opaque type UserId = java.util.UUID

object UserId {

  given TypeMapper[UserId] = new UuidType

}

case class User(id: UserId, firstName: String, lastName: String)

object User extends SimpleTable[User]

def find(id: UserId)(using db: DbApi.Txn): Option[User] = {
  db.run(User.select.filter(x => x.id === id)).headOption
}